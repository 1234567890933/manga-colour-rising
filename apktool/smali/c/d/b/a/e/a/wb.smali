.class public final Lc/d/b/a/e/a/wb;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Ljava/nio/charset/Charset;

.field public static final b:Lc/d/b/a/e/a/vb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/vb<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Lc/d/b/a/e/a/sb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/sb<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/wb;->a:Ljava/nio/charset/Charset;

    new-instance v0, Lc/d/b/a/e/a/vb;

    invoke-direct {v0}, Lc/d/b/a/e/a/vb;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/wb;->b:Lc/d/b/a/e/a/vb;

    sget-object v0, Lc/d/b/a/e/a/ub;->a:Lc/d/b/a/e/a/sb;

    sput-object v0, Lc/d/b/a/e/a/wb;->c:Lc/d/b/a/e/a/sb;

    return-void
.end method
