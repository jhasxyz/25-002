package app.orbit.core.domain.product.service.logic;

import app.orbit.core.domain.product.db.entity.*;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
import app.orbit.core.domain.product.service.ProductService;
import app.orbit.core.domain.product.db.repository.ProductGroupQuery;
import app.orbit.core.domain.product.db.repository.ProductQuery;
import app.orbit.core.domain.ticket.db.repository.TicketQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 상품 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceLogic implements ProductService {
    private final ProductQuery productQuery;
    private final ProductGroupQuery productGroupQuery;
    private final TicketQuery ticketQuery;

    @Override
    @Transactional
    public Product createProduct(Product product) {
        return productQuery.querySave(product);
    }

    @Override
    @Transactional
    public ProductGroup createProductGroup(ProductGroup productGroup) {
        return productGroupQuery.querySave(productGroup);
    }

    @Override
    @Transactional
    public ProductGroup changeProductGroup(ProductGroup productGroup, ProductPlace productPlace, ProductProgram productProgram) {
        productGroup.updateProductPlace(productPlace);
        productGroup.updateProductProgram(productProgram);

        return productGroup;
    }

    @Override
    @Transactional
    public ProductGroup changeProductGroup(ProductGroup productGroup, ProductProgramDetail productProgramDetail) {
        productGroup.updateProductProgramDetail(productProgramDetail);

        return productGroup;
    }

    @Override
    @Transactional
    public ProductGroup changeProductGroupState(ProductGroup productGroup, ProductGroupStateType productGroupStateType) {
        productGroup.updateState(productGroupStateType);

        return productGroup;
    }

    @Override
    @Transactional
    public List<ProductGroup> changeProductGroupsState(LocalDateTime current) {
        List<ProductGroup> productGroups = productGroupQuery.queryGetProductGroupsByDateTime(current, ProductGroupStateType.DISPLAYED);
        productGroups.forEach(productGroup -> changeProductGroupState(productGroup, ProductGroupStateType.DISPLAY_CLOSED));

        return productGroups;
    }

    @Override
    @Transactional
    public ProductGroup deleteProductGroup(ProductGroup productGroup) {
        // 티켓이 발급된 경우 삭제할 수 없다.
        if (ticketQuery.queryGetTicketExistenceByProductGroupId(productGroup.getId())) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_DELETE_BY_TICKET_ISSUED);
        }

        productGroup.delete();

        return productGroup;
    }

    @Override
    @Transactional
    public Product deleteProduct(Long productGroupId, Long productId) {
        Product product = productQuery.queryGetProductByProductId(productId);
        product.validateProductGroupId(productGroupId);
        product.delete();

        return product;
    }
}