.class public final Lc/d/b/a/e/a/ej2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/ri2;

.field public final b:Lc/d/b/a/e/a/cj2;

.field public final c:Ljava/lang/Object;

.field public final d:[Lc/d/b/a/e/a/td2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ri2;Lc/d/b/a/e/a/cj2;Ljava/lang/Object;[Lc/d/b/a/e/a/td2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ej2;->a:Lc/d/b/a/e/a/ri2;

    iput-object p2, p0, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    iput-object p3, p0, Lc/d/b/a/e/a/ej2;->c:Ljava/lang/Object;

    iput-object p4, p0, Lc/d/b/a/e/a/ej2;->d:[Lc/d/b/a/e/a/td2;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/ej2;I)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    aget-object v1, v1, p2

    .line 2
    iget-object v2, p1, Lc/d/b/a/e/a/ej2;->b:Lc/d/b/a/e/a/cj2;

    .line 3
    iget-object v2, v2, Lc/d/b/a/e/a/cj2;->b:[Lc/d/b/a/e/a/ui2;

    aget-object v2, v2, p2

    .line 4
    invoke-static {v1, v2}, Lc/d/b/a/e/a/hk2;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/ej2;->d:[Lc/d/b/a/e/a/td2;

    aget-object v1, v1, p2

    iget-object p1, p1, Lc/d/b/a/e/a/ej2;->d:[Lc/d/b/a/e/a/td2;

    aget-object p1, p1, p2

    invoke-static {v1, p1}, Lc/d/b/a/e/a/hk2;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v0
.end method
