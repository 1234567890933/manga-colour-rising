.class public Lc/d/b/b/y/j;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/b/y/j$b;
    }
.end annotation


# static fields
.field public static final m:Lc/d/b/b/y/c;


# instance fields
.field public a:Lc/d/b/b/y/d;

.field public b:Lc/d/b/b/y/d;

.field public c:Lc/d/b/b/y/d;

.field public d:Lc/d/b/b/y/d;

.field public e:Lc/d/b/b/y/c;

.field public f:Lc/d/b/b/y/c;

.field public g:Lc/d/b/b/y/c;

.field public h:Lc/d/b/b/y/c;

.field public i:Lc/d/b/b/y/f;

.field public j:Lc/d/b/b/y/f;

.field public k:Lc/d/b/b/y/f;

.field public l:Lc/d/b/b/y/f;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/b/y/h;

    const/high16 v1, 0x3f000000    # 0.5f

    invoke-direct {v0, v1}, Lc/d/b/b/y/h;-><init>(F)V

    sput-object v0, Lc/d/b/b/y/j;->m:Lc/d/b/b/y/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lc/d/b/b/y/i;

    invoke-direct {v0}, Lc/d/b/b/y/i;-><init>()V

    .line 2
    iput-object v0, p0, Lc/d/b/b/y/j;->a:Lc/d/b/b/y/d;

    .line 3
    new-instance v0, Lc/d/b/b/y/i;

    invoke-direct {v0}, Lc/d/b/b/y/i;-><init>()V

    .line 4
    iput-object v0, p0, Lc/d/b/b/y/j;->b:Lc/d/b/b/y/d;

    .line 5
    new-instance v0, Lc/d/b/b/y/i;

    invoke-direct {v0}, Lc/d/b/b/y/i;-><init>()V

    .line 6
    iput-object v0, p0, Lc/d/b/b/y/j;->c:Lc/d/b/b/y/d;

    .line 7
    new-instance v0, Lc/d/b/b/y/i;

    invoke-direct {v0}, Lc/d/b/b/y/i;-><init>()V

    .line 8
    iput-object v0, p0, Lc/d/b/b/y/j;->d:Lc/d/b/b/y/d;

    new-instance v0, Lc/d/b/b/y/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lc/d/b/b/y/a;-><init>(F)V

    iput-object v0, p0, Lc/d/b/b/y/j;->e:Lc/d/b/b/y/c;

    new-instance v0, Lc/d/b/b/y/a;

    invoke-direct {v0, v1}, Lc/d/b/b/y/a;-><init>(F)V

    iput-object v0, p0, Lc/d/b/b/y/j;->f:Lc/d/b/b/y/c;

    new-instance v0, Lc/d/b/b/y/a;

    invoke-direct {v0, v1}, Lc/d/b/b/y/a;-><init>(F)V

    iput-object v0, p0, Lc/d/b/b/y/j;->g:Lc/d/b/b/y/c;

    new-instance v0, Lc/d/b/b/y/a;

    invoke-direct {v0, v1}, Lc/d/b/b/y/a;-><init>(F)V

    iput-object v0, p0, Lc/d/b/b/y/j;->h:Lc/d/b/b/y/c;

    .line 9
    new-instance v0, Lc/d/b/b/y/f;

    invoke-direct {v0}, Lc/d/b/b/y/f;-><init>()V

    .line 10
    iput-object v0, p0, Lc/d/b/b/y/j;->i:Lc/d/b/b/y/f;

    .line 11
    new-instance v0, Lc/d/b/b/y/f;

    invoke-direct {v0}, Lc/d/b/b/y/f;-><init>()V

    .line 12
    iput-object v0, p0, Lc/d/b/b/y/j;->j:Lc/d/b/b/y/f;

    .line 13
    new-instance v0, Lc/d/b/b/y/f;

    invoke-direct {v0}, Lc/d/b/b/y/f;-><init>()V

    .line 14
    iput-object v0, p0, Lc/d/b/b/y/j;->k:Lc/d/b/b/y/f;

    .line 15
    new-instance v0, Lc/d/b/b/y/f;

    invoke-direct {v0}, Lc/d/b/b/y/f;-><init>()V

    .line 16
    iput-object v0, p0, Lc/d/b/b/y/j;->l:Lc/d/b/b/y/f;

    return-void
.end method

.method public constructor <init>(Lc/d/b/b/y/j$b;Lc/d/b/b/y/j$a;)V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iget-object p2, p1, Lc/d/b/b/y/j$b;->a:Lc/d/b/b/y/d;

    .line 19
    iput-object p2, p0, Lc/d/b/b/y/j;->a:Lc/d/b/b/y/d;

    .line 20
    iget-object p2, p1, Lc/d/b/b/y/j$b;->b:Lc/d/b/b/y/d;

    .line 21
    iput-object p2, p0, Lc/d/b/b/y/j;->b:Lc/d/b/b/y/d;

    .line 22
    iget-object p2, p1, Lc/d/b/b/y/j$b;->c:Lc/d/b/b/y/d;

    .line 23
    iput-object p2, p0, Lc/d/b/b/y/j;->c:Lc/d/b/b/y/d;

    .line 24
    iget-object p2, p1, Lc/d/b/b/y/j$b;->d:Lc/d/b/b/y/d;

    .line 25
    iput-object p2, p0, Lc/d/b/b/y/j;->d:Lc/d/b/b/y/d;

    .line 26
    iget-object p2, p1, Lc/d/b/b/y/j$b;->e:Lc/d/b/b/y/c;

    .line 27
    iput-object p2, p0, Lc/d/b/b/y/j;->e:Lc/d/b/b/y/c;

    .line 28
    iget-object p2, p1, Lc/d/b/b/y/j$b;->f:Lc/d/b/b/y/c;

    .line 29
    iput-object p2, p0, Lc/d/b/b/y/j;->f:Lc/d/b/b/y/c;

    .line 30
    iget-object p2, p1, Lc/d/b/b/y/j$b;->g:Lc/d/b/b/y/c;

    .line 31
    iput-object p2, p0, Lc/d/b/b/y/j;->g:Lc/d/b/b/y/c;

    .line 32
    iget-object p2, p1, Lc/d/b/b/y/j$b;->h:Lc/d/b/b/y/c;

    .line 33
    iput-object p2, p0, Lc/d/b/b/y/j;->h:Lc/d/b/b/y/c;

    .line 34
    iget-object p2, p1, Lc/d/b/b/y/j$b;->i:Lc/d/b/b/y/f;

    .line 35
    iput-object p2, p0, Lc/d/b/b/y/j;->i:Lc/d/b/b/y/f;

    .line 36
    iget-object p2, p1, Lc/d/b/b/y/j$b;->j:Lc/d/b/b/y/f;

    .line 37
    iput-object p2, p0, Lc/d/b/b/y/j;->j:Lc/d/b/b/y/f;

    .line 38
    iget-object p2, p1, Lc/d/b/b/y/j$b;->k:Lc/d/b/b/y/f;

    .line 39
    iput-object p2, p0, Lc/d/b/b/y/j;->k:Lc/d/b/b/y/f;

    .line 40
    iget-object p1, p1, Lc/d/b/b/y/j$b;->l:Lc/d/b/b/y/f;

    .line 41
    iput-object p1, p0, Lc/d/b/b/y/j;->l:Lc/d/b/b/y/f;

    return-void
.end method

.method public static a(Landroid/content/Context;IILc/d/b/b/y/c;)Lc/d/b/b/y/j$b;
    .locals 6

    if-eqz p2, :cond_0

    new-instance v0, Landroid/view/ContextThemeWrapper;

    invoke-direct {v0, p0, p1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    move p1, p2

    move-object p0, v0

    :cond_0
    sget-object p2, Lc/d/b/b/b;->B:[I

    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p0

    const/4 p1, 0x0

    :try_start_0
    invoke-virtual {p0, p1, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    const/4 p2, 0x3

    invoke-virtual {p0, p2, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    const/4 v0, 0x4

    invoke-virtual {p0, v0, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    const/4 v1, 0x2

    invoke-virtual {p0, v1, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    const/4 v2, 0x1

    invoke-virtual {p0, v2, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    const/4 v2, 0x5

    invoke-static {p0, v2, p3}, Lc/d/b/b/y/j;->c(Landroid/content/res/TypedArray;ILc/d/b/b/y/c;)Lc/d/b/b/y/c;

    move-result-object p3

    const/16 v2, 0x8

    invoke-static {p0, v2, p3}, Lc/d/b/b/y/j;->c(Landroid/content/res/TypedArray;ILc/d/b/b/y/c;)Lc/d/b/b/y/c;

    move-result-object v2

    const/16 v3, 0x9

    invoke-static {p0, v3, p3}, Lc/d/b/b/y/j;->c(Landroid/content/res/TypedArray;ILc/d/b/b/y/c;)Lc/d/b/b/y/c;

    move-result-object v3

    const/4 v4, 0x7

    invoke-static {p0, v4, p3}, Lc/d/b/b/y/j;->c(Landroid/content/res/TypedArray;ILc/d/b/b/y/c;)Lc/d/b/b/y/c;

    move-result-object v4

    const/4 v5, 0x6

    invoke-static {p0, v5, p3}, Lc/d/b/b/y/j;->c(Landroid/content/res/TypedArray;ILc/d/b/b/y/c;)Lc/d/b/b/y/c;

    move-result-object p3

    new-instance v5, Lc/d/b/b/y/j$b;

    invoke-direct {v5}, Lc/d/b/b/y/j$b;-><init>()V

    .line 1
    invoke-static {p2}, Lc/d/b/b/a;->f(I)Lc/d/b/b/y/d;

    move-result-object p2

    .line 2
    iput-object p2, v5, Lc/d/b/b/y/j$b;->a:Lc/d/b/b/y/d;

    invoke-static {p2}, Lc/d/b/b/y/j$b;->b(Lc/d/b/b/y/d;)F

    .line 3
    iput-object v2, v5, Lc/d/b/b/y/j$b;->e:Lc/d/b/b/y/c;

    .line 4
    invoke-static {v0}, Lc/d/b/b/a;->f(I)Lc/d/b/b/y/d;

    move-result-object p2

    .line 5
    iput-object p2, v5, Lc/d/b/b/y/j$b;->b:Lc/d/b/b/y/d;

    invoke-static {p2}, Lc/d/b/b/y/j$b;->b(Lc/d/b/b/y/d;)F

    .line 6
    iput-object v3, v5, Lc/d/b/b/y/j$b;->f:Lc/d/b/b/y/c;

    .line 7
    invoke-static {v1}, Lc/d/b/b/a;->f(I)Lc/d/b/b/y/d;

    move-result-object p2

    .line 8
    iput-object p2, v5, Lc/d/b/b/y/j$b;->c:Lc/d/b/b/y/d;

    invoke-static {p2}, Lc/d/b/b/y/j$b;->b(Lc/d/b/b/y/d;)F

    .line 9
    iput-object v4, v5, Lc/d/b/b/y/j$b;->g:Lc/d/b/b/y/c;

    .line 10
    invoke-static {p1}, Lc/d/b/b/a;->f(I)Lc/d/b/b/y/d;

    move-result-object p1

    .line 11
    iput-object p1, v5, Lc/d/b/b/y/j$b;->d:Lc/d/b/b/y/d;

    invoke-static {p1}, Lc/d/b/b/y/j$b;->b(Lc/d/b/b/y/d;)F

    .line 12
    iput-object p3, v5, Lc/d/b/b/y/j$b;->h:Lc/d/b/b/y/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    return-object v5

    :catchall_0
    move-exception p1

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    throw p1
.end method

.method public static b(Landroid/content/Context;Landroid/util/AttributeSet;IILc/d/b/b/y/c;)Lc/d/b/b/y/j$b;
    .locals 1

    sget-object v0, Lc/d/b/b/b;->v:[I

    invoke-virtual {p0, p1, v0, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    const/4 v0, 0x1

    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-static {p0, p3, p2, p4}, Lc/d/b/b/y/j;->a(Landroid/content/Context;IILc/d/b/b/y/c;)Lc/d/b/b/y/j$b;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/res/TypedArray;ILc/d/b/b/y/c;)Lc/d/b/b/y/c;
    .locals 2

    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p2

    :cond_0
    iget v0, p1, Landroid/util/TypedValue;->type:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_1

    new-instance p2, Lc/d/b/b/y/a;

    iget p1, p1, Landroid/util/TypedValue;->data:I

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    invoke-static {p1, p0}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result p0

    int-to-float p0, p0

    invoke-direct {p2, p0}, Lc/d/b/b/y/a;-><init>(F)V

    return-object p2

    :cond_1
    const/4 p0, 0x6

    if-ne v0, p0, :cond_2

    new-instance p0, Lc/d/b/b/y/h;

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p1, p2, p2}, Landroid/util/TypedValue;->getFraction(FF)F

    move-result p1

    invoke-direct {p0, p1}, Lc/d/b/b/y/h;-><init>(F)V

    return-object p0

    :cond_2
    return-object p2
.end method


# virtual methods
.method public d(Landroid/graphics/RectF;)Z
    .locals 5

    const-class v0, Lc/d/b/b/y/f;

    iget-object v1, p0, Lc/d/b/b/y/j;->l:Lc/d/b/b/y/f;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/b/y/j;->j:Lc/d/b/b/y/f;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/b/y/j;->i:Lc/d/b/b/y/f;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/b/y/j;->k:Lc/d/b/b/y/f;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    iget-object v1, p0, Lc/d/b/b/y/j;->e:Lc/d/b/b/y/c;

    invoke-interface {v1, p1}, Lc/d/b/b/y/c;->a(Landroid/graphics/RectF;)F

    move-result v1

    iget-object v4, p0, Lc/d/b/b/y/j;->f:Lc/d/b/b/y/c;

    invoke-interface {v4, p1}, Lc/d/b/b/y/c;->a(Landroid/graphics/RectF;)F

    move-result v4

    cmpl-float v4, v4, v1

    if-nez v4, :cond_1

    iget-object v4, p0, Lc/d/b/b/y/j;->h:Lc/d/b/b/y/c;

    invoke-interface {v4, p1}, Lc/d/b/b/y/c;->a(Landroid/graphics/RectF;)F

    move-result v4

    cmpl-float v4, v4, v1

    if-nez v4, :cond_1

    iget-object v4, p0, Lc/d/b/b/y/j;->g:Lc/d/b/b/y/c;

    invoke-interface {v4, p1}, Lc/d/b/b/y/c;->a(Landroid/graphics/RectF;)F

    move-result p1

    cmpl-float p1, p1, v1

    if-nez p1, :cond_1

    move p1, v2

    goto :goto_1

    :cond_1
    move p1, v3

    :goto_1
    iget-object v1, p0, Lc/d/b/b/y/j;->b:Lc/d/b/b/y/d;

    instance-of v1, v1, Lc/d/b/b/y/i;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lc/d/b/b/y/j;->a:Lc/d/b/b/y/d;

    instance-of v1, v1, Lc/d/b/b/y/i;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lc/d/b/b/y/j;->c:Lc/d/b/b/y/d;

    instance-of v1, v1, Lc/d/b/b/y/i;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lc/d/b/b/y/j;->d:Lc/d/b/b/y/d;

    instance-of v1, v1, Lc/d/b/b/y/i;

    if-eqz v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    move v1, v3

    :goto_2
    if-eqz v0, :cond_3

    if-eqz p1, :cond_3

    if-eqz v1, :cond_3

    goto :goto_3

    :cond_3
    move v2, v3

    :goto_3
    return v2
.end method

.method public e(F)Lc/d/b/b/y/j;
    .locals 1

    .line 1
    new-instance v0, Lc/d/b/b/y/j$b;

    invoke-direct {v0, p0}, Lc/d/b/b/y/j$b;-><init>(Lc/d/b/b/y/j;)V

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/b/y/j$b;->c(F)Lc/d/b/b/y/j$b;

    invoke-virtual {v0}, Lc/d/b/b/y/j$b;->a()Lc/d/b/b/y/j;

    move-result-object p1

    return-object p1
.end method
