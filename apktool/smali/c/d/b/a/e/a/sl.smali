.class public final Lc/d/b/a/e/a/sl;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/sl;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/sl;->c:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/sl;->b:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/a/u/a;->b(Landroid/content/Context;)Lc/d/b/a/a/u/a$a;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/sl;->c:Lc/d/b/a/e/a/dn;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lc/d/b/a/b/e; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    :goto_0
    iget-object v1, p0, Lc/d/b/a/e/a/sl;->c:Lc/d/b/a/e/a/dn;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    const-string v1, "Exception while getting advertising Id info"

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
