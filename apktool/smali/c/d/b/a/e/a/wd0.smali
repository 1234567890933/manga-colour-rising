.class public final Lc/d/b/a/e/a/wd0;
.super Lc/d/b/a/e/a/i5;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/ke0;

.field public c:Lc/d/b/a/c/a;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ke0;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/i5;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    return-void
.end method

.method public static D3(Lc/d/b/a/c/a;)F
    .locals 3

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    invoke-static {p0}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/graphics/drawable/Drawable;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v1

    if-eq v1, v2, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result p0

    int-to-float p0, p0

    div-float/2addr v0, p0

    :cond_1
    return v0
.end method


# virtual methods
.method public final g()Lc/d/b/a/c/a;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/wd0;->c:Lc/d/b/a/c/a;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ke0;->w()Lc/d/b/a/e/a/l5;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    invoke-interface {v0}, Lc/d/b/a/e/a/l5;->a()Lc/d/b/a/c/a;

    move-result-object v0

    return-object v0
.end method

.method public final h()Lc/d/b/a/e/a/a1;
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->M3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object v0

    return-object v0
.end method
