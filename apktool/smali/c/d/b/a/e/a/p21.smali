.class public final Lc/d/b/a/e/a/p21;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/b70;


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/v0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/p21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method


# virtual methods
.method public final k(Lc/d/b/a/e/a/js2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/p21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Lc/d/b/a/e/a/o21;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/o21;-><init>(Lc/d/b/a/e/a/js2;)V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method
