.class public final synthetic Lc/d/b/a/e/a/c91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# instance fields
.field public final a:Lc/d/b/a/e/a/d91;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/d91;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/c91;->a:Lc/d/b/a/e/a/d91;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/c91;->a:Lc/d/b/a/e/a/d91;

    check-cast p1, Ljava/lang/Throwable;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object p1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p1, p1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 3
    iget-object p1, v0, Lc/d/b/a/e/a/d91;->a:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object p1, v0

    goto :goto_0

    :cond_0
    const-string v1, "android_id"

    invoke-static {p1, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    new-instance v1, Lc/d/b/a/e/a/e91;

    invoke-direct {v1, v0, p1}, Lc/d/b/a/e/a/e91;-><init>(Lc/d/b/a/a/u/a$a;Ljava/lang/String;)V

    return-object v1
.end method
