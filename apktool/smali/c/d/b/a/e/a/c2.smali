.class public final Lc/d/b/a/e/a/c2;
.super Lc/d/b/a/e/a/c1;
.source ""


# instance fields
.field public final b:Lc/d/b/a/a/q$a;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/q$a;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/c1;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/c2;->b:Lc/d/b/a/a/q$a;

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/c2;->b:Lc/d/b/a/a/q$a;

    invoke-virtual {v0}, Lc/d/b/a/a/q$a;->c()V

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/c2;->b:Lc/d/b/a/a/q$a;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/c2;->b:Lc/d/b/a/a/q$a;

    invoke-virtual {v0}, Lc/d/b/a/a/q$a;->a()V

    return-void
.end method

.method public final g()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/c2;->b:Lc/d/b/a/a/q$a;

    invoke-virtual {v0}, Lc/d/b/a/a/q$a;->b()V

    return-void
.end method

.method public final g1(Z)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/c2;->b:Lc/d/b/a/a/q$a;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
