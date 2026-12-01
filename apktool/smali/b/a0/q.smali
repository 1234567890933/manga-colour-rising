.class public final enum Lb/a0/q;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lb/a0/q;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lb/a0/q;

.field public static final enum c:Lb/a0/q;

.field public static final synthetic d:[Lb/a0/q;


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    new-instance v0, Lb/a0/q;

    const-string v1, "RUN_AS_NON_EXPEDITED_WORK_REQUEST"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lb/a0/q;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lb/a0/q;->b:Lb/a0/q;

    new-instance v1, Lb/a0/q;

    const-string v3, "DROP_WORK_REQUEST"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lb/a0/q;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lb/a0/q;->c:Lb/a0/q;

    const/4 v3, 0x2

    new-array v3, v3, [Lb/a0/q;

    aput-object v0, v3, v2

    aput-object v1, v3, v4

    sput-object v3, Lb/a0/q;->d:[Lb/a0/q;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lb/a0/q;
    .locals 1

    const-class v0, Lb/a0/q;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lb/a0/q;

    return-object p0
.end method

.method public static values()[Lb/a0/q;
    .locals 1

    sget-object v0, Lb/a0/q;->d:[Lb/a0/q;

    invoke-virtual {v0}, [Lb/a0/q;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lb/a0/q;

    return-object v0
.end method
