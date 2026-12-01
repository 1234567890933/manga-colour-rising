.class public final Lc/d/b/a/e/a/he2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:Lc/d/b/a/e/a/ie2;


# direct methods
.method public constructor <init>(Landroid/os/Handler;Lc/d/b/a/e/a/ie2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/a/he2;->a:Landroid/os/Handler;

    iput-object p2, p0, Lc/d/b/a/e/a/he2;->b:Lc/d/b/a/e/a/ie2;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/af2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/he2;->a:Landroid/os/Handler;

    new-instance v1, Lc/d/b/a/e/a/fe2;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/fe2;-><init>(Lc/d/b/a/e/a/he2;Lc/d/b/a/e/a/af2;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
