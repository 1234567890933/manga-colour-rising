.class public final Lc/d/b/a/e/a/ir0;
.super Lc/d/b/a/e/a/vh;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/jr0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/jr0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ir0;->b:Lc/d/b/a/e/a/jr0;

    invoke-direct {p0}, Lc/d/b/a/e/a/vh;-><init>()V

    return-void
.end method


# virtual methods
.method public final q1(Landroid/os/ParcelFileDescriptor;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ir0;->b:Lc/d/b/a/e/a/jr0;

    iget-object v0, v0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    invoke-direct {v1, p1}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    return-void
.end method

.method public final q3(Lc/d/b/a/a/v/b/r;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ir0;->b:Lc/d/b/a/e/a/jr0;

    iget-object v0, v0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Lc/d/b/a/a/v/b/q;

    iget-object v2, p1, Lc/d/b/a/a/v/b/r;->b:Ljava/lang/String;

    iget p1, p1, Lc/d/b/a/a/v/b/r;->c:I

    invoke-direct {v1, v2, p1}, Lc/d/b/a/a/v/b/q;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method
