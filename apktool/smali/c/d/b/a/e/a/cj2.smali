.class public final Lc/d/b/a/e/a/cj2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:I

.field public final b:[Lc/d/b/a/e/a/ui2;


# direct methods
.method public varargs constructor <init>([Lc/d/b/a/e/a/ui2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    return-void
.end method


# virtual methods
.method public final a(I)Lc/d/b/a/e/a/ui2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_2

    const-class v0, Lc/d/b/a/e/a/cj2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Lc/d/b/a/e/a/cj2;

    iget-object v0, p0, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    iget-object p1, p1, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/cj2;->a:I

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    add-int/lit16 v0, v0, 0x20f

    iput v0, p0, Lc/d/b/a/e/a/cj2;->a:I

    :cond_0
    return v0
.end method
