.class public final synthetic Lc/d/b/a/e/a/s2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/dq1;


# instance fields
.field public final a:Lc/d/b/a/e/a/u2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/u2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/s2;->a:Lc/d/b/a/e/a/u2;

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/s2;->a:Lc/d/b/a/e/a/u2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/u2;->e:Landroid/content/SharedPreferences;

    const-string v1, "flag_configuration"

    const-string v2, "{}"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
